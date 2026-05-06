//ODA Generated JavaScript Stub for jbbenefitonline221VS.java.getac10
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getac10Stub.js"></script>
function getac10(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbbenefitonline221/Getac10Action.do?method=getac10',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

