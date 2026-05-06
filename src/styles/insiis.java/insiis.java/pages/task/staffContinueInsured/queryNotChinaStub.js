//ODA Generated JavaScript Stub for GinsengProtectRegistrationVS.java.queryNotChina
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryNotChinaStub.js"></script>
function queryNotChina(projid,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.projid = projid;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/ginsengprotectregistration/QueryNotChinaAction.do?method=queryNotChina',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

