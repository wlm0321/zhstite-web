//ODA Generated JavaScript Stub for BusinesAccountVS.java.load
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadStub.js"></script>
function load(ead016,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead016 = ead016;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/businesaccount/LoadAction.do?method=load',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

