//ODA Generated JavaScript Stub for CivilMedReimbursedVS.java.checkFamilyInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkFamilyInfoStub.js"></script>
function checkFamilyInfo(hkc001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.hkc001 = hkc001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/civilmedreimbursed/CheckFamilyInfoAction.do?method=checkFamilyInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

