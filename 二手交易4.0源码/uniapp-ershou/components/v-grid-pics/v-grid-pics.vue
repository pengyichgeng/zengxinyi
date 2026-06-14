<template>
  <view class="grid_pics">
    <view class="grid_item" v-for="(item, index) in list" :key="index" @click="$emit('click', index)">
      <u-transition mode="fade" :show="show" :duration="fade ? 1000 : 0">
        <image :src="item" :lazy-load="true" mode="aspectFill" radius="8rpx" width="100%"></image>
      </u-transition>
    </view>
  </view>
</template>


<script>
export default {
  props: {
    fade: {
      type: Boolean,
      default: true
    },
    list: {
      type: Array,
      default: () => []
    }
  },
  data() {
    return {
      show: false,
    }
  },
  mounted() {
    this.show = true
  },
}
</script>


<style lang="scss" scoped>
.grid_pics {
  // @include grid-layout(3, 12rpx, 12rpx);
	display: grid;
	grid-template-columns: repeat(3, 1fr);
	grid-column-gap: 12rpx;
	grid-row-gap: 12rpx;
	// grid-layout($col, $colGap, $rowGap: 0rpx)
	// @include grid-layout(3, 40rpx, 40rpx);
  padding: 28rpx 0;

  .grid_item {
    padding-bottom: 100%;
    position: relative;
    overflow: hidden;

    image {
      position: absolute;
      left: 50%;
      top: 50%;
      transform: translate(-50%, -50%);
      height: 100% !important;
    }
  }
}
</style>