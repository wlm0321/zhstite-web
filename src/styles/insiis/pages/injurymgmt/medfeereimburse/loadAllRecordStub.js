//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.loadAllRecord
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadAllRecordStub.js"></script>
function loadAllRecord(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/LoadAllRecordAction.do?method=loadAllRecord',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

