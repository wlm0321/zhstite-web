//ODA Generated JavaScript Stub for YearPolParMgmtVS.java.getAa02Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAa02InfoStub.js"></script>
function getAa02Info(eaa022,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaa022 = eaa022;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/yearpolicypara/GetAa02InfoAction.do?method=getAa02Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

