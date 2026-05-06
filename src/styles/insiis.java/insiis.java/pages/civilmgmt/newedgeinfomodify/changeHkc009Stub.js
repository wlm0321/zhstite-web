//ODA Generated JavaScript Stub for NewEdgeInfoModifyVS.java.changeHkc009
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="changeHkc009Stub.js"></script>
function changeHkc009(hkc009,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.hkc009 = hkc009;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilmgmt/newedgeinfomodify/ChangeHkc009Action.do?method=changeHkc009',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

