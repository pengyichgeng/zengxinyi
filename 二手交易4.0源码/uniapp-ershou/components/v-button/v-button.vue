<template>
  <view hover-class="clickable"
    :class="['btn', 'flex', 'jc', 'alic', { disabled: type === 'disabled', active: type === 'active', inactive: type === 'inactive' }]"
    :style="[{ width, height: complete_unit(height), borderRadius: `${remove_unit(height)}rpx` }]"
    @click.stop="$emit('click', $event)">
    <view style="padding: 0 30rpx;" :style="[{ fontSize }]" :class="['nowrap', { bold }]">
      <slot></slot>
    </view>
  </view>
</template>


<script>
import { complete_unit, remove_unit } from '@/utils'
export default {
  props: {
    type: {
      type: String,
      default: 'inactive'
    },
    height: {
      type: String | Number,
      default: '60rpx'
    },
    width: {
      type: String | Number,
      default: '140rpx'
    },
    fontSize: {
      type: String | Number
    },
    bold: {
      type: Boolean,
      default: true
    }
  },
  data() {
    return { complete_unit, remove_unit }
  }
}
</script>


<style lang="scss" scoped>
.btn {
  min-width: 140rpx;
  max-width: 686rpx;
  box-sizing: border-box;
  font-size: 24rpx;
}

.disabled {
  border: 2rpx solid #ccc;
  background: #fff;
  color: #999;
}

.active {
  background:  #27AE60;
  color: #000;
}

.inactive {
  background: #F5F5F5;
  color: #333333;
}

.clickable {
  filter: brightness(.8);
}
</style>