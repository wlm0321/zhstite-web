//ODA Generated JavaScript Stub for jbcashimportVS.java.getyear
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getyearStub.js"></script>
function getyear(eaa021,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaa021 = eaa021;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbcashimport/GetyearAction.do?method=getyear',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

