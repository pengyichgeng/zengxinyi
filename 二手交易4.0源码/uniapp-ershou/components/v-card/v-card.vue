<template>
  <view class="card" :style="[{ borderRadius, width }]" @click="$emit('click')">
    <view class="card_header flex sb alib" :class="{ headerBorder }" v-if="title">
      <text>{{ title }}</text>
      <slot name="more"></slot>
    </view>
    <view class="card_content" :style="[{ padding }]">
      <slot></slot>
    </view>
  </view>
</template>


<script>
export default {
  props: {
    borderRadius: {
      type: String,
      default: "24rpx"
    },
    padding: {
      type: String,
      default: "24rpx"
    },
    width: {
      type: String,
      default: "686rpx"
    },
    title: {
      type: String,
      default: ''
    },
    headerBorder: {
      type: Boolean,
      default: true
    }
  }
}
</script>


<style lang="scss" scoped>
$header_height: 100rpx;

.card {
  margin: 0 auto;
  margin-bottom: 22rpx;
  background: #fff;
  position: relative;
  // z-index: 1;

  &>view {
    box-sizing: border-box;
  }

  &_header {
    height: $header_height;
    position: relative;
    padding-top: 36rpx;
    padding-left: 32rpx;
    padding-right: 32rpx;
    font-weight: bold;
  }

  &__content {}

  .headerBorder {
    &::before {
      content: '';
      position: absolute;
      bottom: 0;
      left: 0;
      width: 100%;
      height: 2rpx;
      background: #eee;
    }
  }
}
</style>