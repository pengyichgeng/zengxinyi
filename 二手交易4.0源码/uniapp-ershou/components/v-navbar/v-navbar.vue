<template>
  <u-navbar :left-text="backText" :bgColor="bgColor" :placeholder="placeholder">
    <view slot="left" class="flex alib" @click="deltaBack(1)">
      <slot name="left">
        <template>
          <u-icon name="arrow-left" v-if="!tabbarPage"></u-icon>
          <text v-if="backText">{{ backText }}</text>
        </template>
      </slot>
    </view>
    <view slot="center">
      <slot name="center"></slot>
    </view>
  </u-navbar>
</template>


<script>
export default {
  props: {
    backText: {
      type: String,
      default: ''
    },
    tabbarPage: {
      type: Boolean,
      default: false
    },
    bgColor: {
      type: String,
      default: '#fff'
    },
    placeholder: {
      type: Boolean,
      default: true
    }
  },
	methods:{
		deltaBack(){
			uni.navigateBack()
		}
	}
}
</script>


<style lang="scss" scoped></style>