//ODA Generated JavaScript Stub for FoundItemVS.java.load
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadStub.js"></script>
function load(aaa157,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa157 = aaa157;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/founditem/LoadAction.do?method=load',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

