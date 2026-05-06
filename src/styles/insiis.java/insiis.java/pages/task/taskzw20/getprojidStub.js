//ODA Generated JavaScript Stub for TaskZw20VS.java.getprojid
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getprojidStub.js"></script>
function getprojid(projid,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.projid = projid;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/taskzw20/GetprojidAction.do?method=getprojid',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

