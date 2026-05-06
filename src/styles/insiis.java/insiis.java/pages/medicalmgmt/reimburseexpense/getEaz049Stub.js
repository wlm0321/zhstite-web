//ODA Generated JavaScript Stub for CardReadAcceptVS.java.getEaz049
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEaz049Stub.js"></script>
function getEaz049(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/GetEaz049Action.do?method=getEaz049',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

