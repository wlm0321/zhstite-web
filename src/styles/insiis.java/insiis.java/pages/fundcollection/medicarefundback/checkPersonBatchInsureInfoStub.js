//ODA Generated JavaScript Stub for MedicareFundBackVS.java.checkPersonBatchInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonBatchInsureInfoStub.js"></script>
function checkPersonBatchInsureInfo(ac01Data,aaa121,aaa122,aaa123,aic020,aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ac01Data = ac01Data;
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  ODA_TRANSMIT_OBJECT.aaa122 = aaa122;
  ODA_TRANSMIT_OBJECT.aaa123 = aaa123;
  ODA_TRANSMIT_OBJECT.aic020 = aic020;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/medicarefundback/CheckPersonBatchInsureInfoAction.do?method=checkPersonBatchInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

