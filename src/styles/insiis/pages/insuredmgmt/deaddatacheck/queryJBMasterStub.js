//ODA Generated JavaScript Stub for NewpeopleSHVS.java.queryJBMaster
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryJBMasterStub.js"></script>
function queryJBMaster(qemDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qemDTO = qemDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/deaddatacheck/QueryJBMasterAction.do?method=queryJBMaster',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

