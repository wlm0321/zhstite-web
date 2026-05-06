//ODA Generated JavaScript Stub for SpecialCareEntryVS.java.checkInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkInsureInfoStub.js"></script>
function checkInsureInfo(acn5Data,aae030,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.acn5Data = acn5Data;
  ODA_TRANSMIT_OBJECT.aae030 = aae030;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/specialcareentry/CheckInsureInfoAction.do?method=checkInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

