//ODA Generated JavaScript Stub for BatchInsureRegVS.java.checkBatchInsureReg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkBatchInsureRegStub.js"></script>
function checkBatchInsureReg(db01Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.db01Data = db01Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/batchinsurereg/CheckBatchInsureRegAction.do?method=checkBatchInsureReg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

