//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.getKz09Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getKz09InfoStub.js"></script>
function getKz09Info(eke009,aaz107,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eke009 = eke009;
  ODA_TRANSMIT_OBJECT.aaz107 = aaz107;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/GetKz09InfoAction.do?method=getKz09Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

