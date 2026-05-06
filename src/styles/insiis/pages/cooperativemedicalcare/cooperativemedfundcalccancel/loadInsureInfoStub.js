//ODA Generated JavaScript Stub for CooperativeMedFundCalcCancelVS.java.loadInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadInsureInfoStub.js"></script>
function loadInsureInfo(aaz001,aac001,eac132,aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac132 = eac132;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/cooperativemedfundcalccancel/LoadInsureInfoAction.do?method=loadInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

