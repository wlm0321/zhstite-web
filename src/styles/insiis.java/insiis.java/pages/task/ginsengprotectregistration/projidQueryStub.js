//ODA Generated JavaScript Stub for GinsengProtectRegistrationVS.java.projidQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="projidQueryStub.js"></script>
function projidQuery(porjid,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.porjid = porjid;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/ginsengprotectregistration/ProjidQueryAction.do?method=projidQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

