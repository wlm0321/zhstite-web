//ODA Generated JavaScript Stub for BatchExecuteBusinessVS.java.getBusinessRecord
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBusinessRecordStub.js"></script>
function getBusinessRecord(eaz083,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaz083 = eaz083;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/batchexecutebusiness/GetBusinessRecordAction.do?method=getBusinessRecord',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

