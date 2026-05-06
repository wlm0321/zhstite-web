//ODA Generated JavaScript Stub for BatchInsureAddVS.java.checkPersonBatchInsure
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonBatchInsureStub.js"></script>
function checkPersonBatchInsure(ac01Data,aae140,payBaseFlag,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ac01Data = ac01Data;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.payBaseFlag = payBaseFlag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/batchinsureadd/CheckPersonBatchInsureAction.do?method=checkPersonBatchInsure',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

