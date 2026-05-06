//ODA Generated JavaScript Stub for GinsengProtectRuralVS.java.findEac066
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findEac066Stub.js"></script>
function findEac066(aac012,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac012 = aac012;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/ginsengprotectrural/FindEac066Action.do?method=findEac066',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

