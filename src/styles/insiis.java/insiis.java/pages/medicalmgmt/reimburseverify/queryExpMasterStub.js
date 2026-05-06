//ODA Generated JavaScript Stub for ReimburseVerifyVS.java.queryExpMaster
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryExpMasterStub.js"></script>
function queryExpMaster(qemDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qemDTO = qemDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseverify/QueryExpMasterAction.do?method=queryExpMaster',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

