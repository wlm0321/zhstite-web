//ODA Generated JavaScript Stub for PoliceDataCheckVS.java.check
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkStub.js"></script>
function check(grid,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.grid = grid;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/policedatacheck/CheckAction.do?method=check',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

