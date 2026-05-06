//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.loadLastRecord
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadLastRecordStub.js"></script>
function loadLastRecord(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/LoadLastRecordAction.do?method=loadLastRecord',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

