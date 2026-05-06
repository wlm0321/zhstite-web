//ODA Generated JavaScript Stub for FlexibleStopVS.java.flexibleQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="flexibleQueryStub.js"></script>
function flexibleQuery(projid,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.projid = projid;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/flexible/FlexibleQueryAction.do?method=flexibleQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

