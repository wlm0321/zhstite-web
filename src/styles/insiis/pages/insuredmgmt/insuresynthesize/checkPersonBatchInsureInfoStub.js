//ODA Generated JavaScript Stub for InsureTakeLandVS.java.checkPersonBatchInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonBatchInsureInfoStub.js"></script>
function checkPersonBatchInsureInfo(ac01Data,aaa121,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ac01Data = ac01Data;
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insuresynthesize/CheckPersonBatchInsureInfoAction.do?method=checkPersonBatchInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

