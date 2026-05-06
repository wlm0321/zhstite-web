//ODA Generated JavaScript Stub for TestVS.java.getAab030
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAab030Stub.js"></script>
function getAab030(aab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivealter/GetAab030Action.do?method=getAab030',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

