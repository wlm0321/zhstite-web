//ODA Generated JavaScript Stub for Newpeople2SHVS.java.queryJBMaster
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryJBMasterStub.js"></script>
function queryJBMaster(qemDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qemDTO = qemDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/jbercish/QueryJBMasterAction.do?method=queryJBMaster',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

