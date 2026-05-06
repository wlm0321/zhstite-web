//ODA Generated JavaScript Stub for JgbrenyuantbVS.java.checkpiliang
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkpiliangStub.js"></script>
function checkpiliang(gridData,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.gridData = gridData;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/jgbrenyuantb/CheckpiliangAction.do?method=checkpiliang',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

