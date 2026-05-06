//ODA Generated JavaScript Stub for medicalinsurancePaymentImportVS.java.checkmedcainfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkmedcainfoStub.js"></script>
function checkmedcainfo(info,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.info = info;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medicalinsurancePaymentImport/CheckmedcainfoAction.do?method=checkmedcainfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

