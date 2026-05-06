//ODA Generated JavaScript Stub for MedtijianImportVS.java.checkmedinfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkmedinfoStub.js"></script>
function checkmedinfo(eke054,info,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eke054 = eke054;
  ODA_TRANSMIT_OBJECT.info = info;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medtijianimport/CheckmedinfoAction.do?method=checkmedinfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

