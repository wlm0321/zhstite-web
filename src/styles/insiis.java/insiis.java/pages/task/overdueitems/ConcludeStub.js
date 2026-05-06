//ODA Generated JavaScript Stub for OverdueItemsVS.java.Conclude
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="ConcludeStub.js"></script>
function Conclude(projid,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.projid = projid;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/overdueitems/ConcludeAction.do?method=Conclude',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

