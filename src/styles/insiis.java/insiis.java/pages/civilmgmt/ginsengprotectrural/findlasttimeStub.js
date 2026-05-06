//ODA Generated JavaScript Stub for GinsengProtectRuralVS.java.findlasttime
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findlasttimeStub.js"></script>
function findlasttime(aac001,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/ginsengprotectrural/FindlasttimeAction.do?method=findlasttime',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

