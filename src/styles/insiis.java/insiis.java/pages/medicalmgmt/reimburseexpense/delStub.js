//ODA Generated JavaScript Stub for CardReadAcceptVS.java.del
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="delStub.js"></script>
function del(aae610,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae610 = aae610;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/DelAction.do?method=del',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

