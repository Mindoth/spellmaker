package net.mindoth.spellmaker.util.spellform;

import com.google.common.collect.Lists;
import net.mindoth.shadowizardlib.event.LightEvents;
import net.mindoth.shadowizardlib.event.ShadowEvents;
import net.mindoth.shadowizardlib.util.DimVec3;
import net.mindoth.shadowizardlib.util.MultiBlockHitResult;
import net.mindoth.shadowizardlib.util.MultiEntityHitResult;
import net.mindoth.spellmaker.entity.ProjectileSpellMultiEntity;
import net.mindoth.spellmaker.item.sigil.AbstractSigilItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

public class AreaAroundCasterForm extends AbstractSpellForm {

    public AreaAroundCasterForm(float cost) {
        super(cost);
    }

    @Override
    public boolean castMagick(Entity source, Entity directSource, LinkedHashMap<AbstractSigilItem, List<Integer>> map) {
        Level level = source.level();
        AABB box = source.getBoundingBox().inflate(1.5D, 0.0D, 1.5D);
        List<Entity> list = level.getEntities(source, box).stream().filter((entity -> entity instanceof LivingEntity)).toList();
        MultiEntityHitResult mEntityResult = new MultiEntityHitResult(source, list, new DimVec3(source.position(), source.level()));
        for ( AbstractSigilItem sigil : map.keySet() ) sigil.effectOnEntity(source, directSource, map.get(sigil), mEntityResult);

        List<BlockPos> blocks = Lists.newArrayList();
        for ( int x = source.getBlockX() -1; x < source.getBlockX() + 2; x++ ) {
            for ( int y = source.getBlockY(); y < source.getBlockY() + 2; y++ ) {
                for ( int z = source.getBlockZ() - 1; z < source.getBlockZ() + 2; z++ ) {
                    BlockPos newPos = new BlockPos(x, y, z);
                    if ( !newPos.equals(source.getOnPos()) && !newPos.equals(source.getOnPos().above()) ) blocks.add(newPos);
                }
            }
        }
        MultiBlockHitResult mBlockResult = new MultiBlockHitResult(Direction.UP, false, blocks, new DimVec3(source.position(), level));
        for ( AbstractSigilItem sigil : map.keySet() ) sigil.effectOnBlock(source, directSource, map.get(sigil), mBlockResult);
        aoeCircleSpellParticles(Direction.UP, ShadowEvents.getEntityCenter(directSource), box, level, getColorStats(map));

        return true;
    }

    public static void aoeCircleSpellParticles(Direction dir, Vec3 pos, AABB box, Level level, HashMap<String, Float> stats) {
        int numOfPoints = 32;
        double speed = 0.25D;
        for ( int i = 0; i < numOfPoints; ++i ) {
            double angle = Math.toRadians(((double) i / numOfPoints) * 360);
            double x;
            double y;
            double z;
            if ( dir == Direction.NORTH || dir == Direction.SOUTH ) {
                x = Math.cos(angle);
                y = Math.sin(angle);
                z = 0;
            }
            else if ( dir == Direction.EAST || dir == Direction.WEST ) {
                x = 0;
                y = Math.sin(angle);
                z = Math.cos(angle);
            }
            else {
                x = Math.cos(angle);
                y = 0;
                z = Math.sin(angle);
            }
            LightEvents.generateParticles(pos, box.getCenter(), level, 0.15F, 10, x * speed, y * speed, z * speed, stats);
        }
    }
}
