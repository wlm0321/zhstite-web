//ODA Generated JavaScript Stub for jbRuralOldageTransferVS.java.selectGird
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectGirdStub.js"></script>
function selectGird(aac001,eac061,money_y,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac061 = eac061;
  ODA_TRANSMIT_OBJECT.money_y = money_y;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbruraloldagetransfer/SelectGirdAction.do?method=selectGird',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

