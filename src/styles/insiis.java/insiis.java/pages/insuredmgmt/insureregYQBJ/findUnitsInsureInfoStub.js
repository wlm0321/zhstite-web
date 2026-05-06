//ODA Generated JavaScript Stub for AddRegVS.java.findUnitsInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findUnitsInsureInfoStub.js"></script>
function findUnitsInsureInfo(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/FindUnitsInsureInfoAction.do?method=findUnitsInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

