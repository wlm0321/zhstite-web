//ODA Generated JavaScript Stub for BathAlertretireVS.java.checkPersonBatchInsure
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonBatchInsureStub.js"></script>
function checkPersonBatchInsure(ac01Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ac01Data = ac01Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landlessmgmt/landlessfundcalc/CheckPersonBatchInsureAction.do?method=checkPersonBatchInsure',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

