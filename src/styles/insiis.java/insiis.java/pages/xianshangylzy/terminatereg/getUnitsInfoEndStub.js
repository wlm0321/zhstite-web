//ODA Generated JavaScript Stub for EndInsureVS.java.getUnitsInfoEnd
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getUnitsInfoEndStub.js"></script>
function getUnitsInfoEnd(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/terminatereg/GetUnitsInfoEndAction.do?method=getUnitsInfoEnd',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

