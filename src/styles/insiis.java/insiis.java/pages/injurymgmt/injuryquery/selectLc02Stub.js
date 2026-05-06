//ODA Generated JavaScript Stub for InjuryQueryVS.java.selectLc02
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectLc02Stub.js"></script>
function selectLc02(elc308,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.elc308 = elc308;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/injuryquery/SelectLc02Action.do?method=selectLc02',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

