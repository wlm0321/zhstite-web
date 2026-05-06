//ODA Generated JavaScript Stub for PrintCertificateVS.java.findaac003Succ
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findaac003SuccStub.js"></script>
function findaac003Succ(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/printcertificate/Findaac003SuccAction.do?method=findaac003Succ',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

