//ODA Generated JavaScript Stub for CutInsureVS.java.findAab001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findAab001Stub.js"></script>
function findAab001(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/terminatereg/FindAab001Action.do?method=findAab001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

