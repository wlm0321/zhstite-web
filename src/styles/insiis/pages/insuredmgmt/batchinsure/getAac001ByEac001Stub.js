//ODA Generated JavaScript Stub for BatchInsureVS.java.getAac001ByEac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAac001ByEac001Stub.js"></script>
function getAac001ByEac001(eac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/batchinsure/GetAac001ByEac001Action.do?method=getAac001ByEac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

