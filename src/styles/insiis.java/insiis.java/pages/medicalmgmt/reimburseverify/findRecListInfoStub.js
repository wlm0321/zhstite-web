//ODA Generated JavaScript Stub for ReimburseVerifyVS.java.findRecListInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findRecListInfoStub.js"></script>
function findRecListInfo(aaz217,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz217 = aaz217;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseverify/FindRecListInfoAction.do?method=findRecListInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

