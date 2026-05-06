//ODA Generated JavaScript Stub for JBAgricImport1VS.java.sycheckaaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="sycheckaaz001Stub.js"></script>
function sycheckaaz001(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbagricimport1/Sycheckaaz001Action.do?method=sycheckaaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

