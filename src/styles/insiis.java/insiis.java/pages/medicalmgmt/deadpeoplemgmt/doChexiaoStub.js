//ODA Generated JavaScript Stub for DeadpeoplemgmtVS.java.doChexiao
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="doChexiaoStub.js"></script>
function doChexiao(akc058,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.akc058 = akc058;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/deadpeoplemgmt/DoChexiaoAction.do?method=doChexiao',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

