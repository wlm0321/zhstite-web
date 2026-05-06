//ODA Generated JavaScript Stub for CardReadAcceptVS.java.getEaz050
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEaz050Stub.js"></script>
function getEaz050(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/GetEaz050Action.do?method=getEaz050',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

