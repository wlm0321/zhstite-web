//ODA Generated JavaScript Stub for SuburbiaInsure222VS.java.getins222Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getins222InfoStub.js"></script>
function getins222Info(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/suburbiainsure222/Getins222InfoAction.do?method=getins222Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

