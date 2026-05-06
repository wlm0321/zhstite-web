//ODA Generated JavaScript Stub for CardReadAcceptVS.java.getEac014
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEac014Stub.js"></script>
function getEac014(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/GetEac014Action.do?method=getEac014',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

