//ODA Generated JavaScript Stub for JBAgricImport1VS.java.Ac02Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="Ac02InfoStub.js"></script>
function Ac02Info(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbagricimport1/Ac02InfoAction.do?method=Ac02Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

