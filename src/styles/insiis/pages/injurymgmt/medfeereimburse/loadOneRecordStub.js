//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.loadOneRecord
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadOneRecordStub.js"></script>
function loadOneRecord(aaz308,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/LoadOneRecordAction.do?method=loadOneRecord',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

