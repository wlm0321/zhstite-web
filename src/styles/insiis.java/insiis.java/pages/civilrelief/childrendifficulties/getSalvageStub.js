//ODA Generated JavaScript Stub for ChildrendifficultiesVS.java.getSalvage
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getSalvageStub.js"></script>
function getSalvage(hxk002,hkc001,aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.hxk002 = hxk002;
  ODA_TRANSMIT_OBJECT.hkc001 = hkc001;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilrelief/childrendifficulties/GetSalvageAction.do?method=getSalvage',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

