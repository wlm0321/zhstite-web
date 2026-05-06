//ODA Generated JavaScript Stub for ShuXingAlterVS.java.getGridShuXing
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getGridShuXingStub.js"></script>
function getGridShuXing(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/propertyalter/GetGridShuXingAction.do?method=getGridShuXing',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

