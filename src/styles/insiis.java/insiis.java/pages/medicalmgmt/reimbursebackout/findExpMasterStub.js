//ODA Generated JavaScript Stub for ReimburseBackoutVS.java.findExpMaster
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findExpMasterStub.js"></script>
function findExpMaster(qemDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qemDTO = qemDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimbursebackout/FindExpMasterAction.do?method=findExpMaster',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

